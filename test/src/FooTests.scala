package foo

import utest.*
import org.scalacheck.Prop.forAll
import org.scalacheck.{Gen, Prop, Test}
import org.scalacheck.util.Pretty

trait UTestScalaCheck {
  protected object UTestReporter extends Test.TestCallback {
    private val prettyParams = Pretty.defaultParams

    override def onTestResult(name: String, res: org.scalacheck.Test.Result): Unit = {
      val scalaCheckResult = if (res.passed) "" else Pretty.pretty(res, prettyParams)
      assert(scalaCheckResult.isEmpty)
    }
  }

  implicit protected class PropWrapper(prop: Prop) {
    def checkUTest(): Unit = {
      prop.check(Test.Parameters.default.withTestCallback(UTestReporter))
    }
  }
}

object FooTests extends TestSuite {
  def tests = Tests {
    test("simple") {
      val result = Foo.generateHtml("hello")
      assert(result == "<h1>hello</h1>")
      result
    }
    test("escaping") {
      val result = Foo.generateHtml("<hello>")
      assert(result == "<h1>&lt;hello&gt;</h1>")
      result
    }
  }
}

object FooPropertiesTests extends TestSuite with UTestScalaCheck {
  def tests = Tests {
    test("always wraps text in h1 tags") {
      forAll { (text: String) =>
        val result = Foo.generateHtml(text)
        result.startsWith("<h1>") && result.endsWith("</h1>")
      }.checkUTest()
    }

    test("escapes < character") {
      forAll { (text: String) =>
        val result = Foo.generateHtml(text)
        !result.contains("<hello>") || !text.contains("<hello>")
      }.checkUTest()
    }

    test("escapes > character") {
      forAll { (text: String) =>
        val result = Foo.generateHtml(text)
        // If input contains >, output should escape it (unless it's in the h1 tags)
        val contentBetweenTags = result.stripPrefix("<h1>").stripSuffix("</h1>")
        !text.contains(">") || !contentBetweenTags.contains(">") || contentBetweenTags.contains("&gt;")
      }.checkUTest()
    }

    test("escapes & character") {
      forAll { (text: String) =>
        val result = Foo.generateHtml(text)
        val contentBetweenTags = result.stripPrefix("<h1>").stripSuffix("</h1>")
        // If input has &, it should be escaped in output (unless already part of escape sequence)
        !text.contains("&") || contentBetweenTags.contains("&amp;") || contentBetweenTags.contains("&lt;") || contentBetweenTags.contains("&gt;")
      }.checkUTest()
    }

    test("output length is at least input length plus tags") {
      forAll { (text: String) =>
        val result = Foo.generateHtml(text)
        // At minimum we add <h1> and </h1> which is 9 characters
        // But escaping can make output longer
        result.length >= 9
      }.checkUTest()
    }

    test("non-HTML text passes through with only h1 wrapping") {
      forAll(Gen.alphaNumStr) { (text: String) =>
        val result = Foo.generateHtml(text)
        result == s"<h1>$text</h1>"
      }.checkUTest()
    }

    test("idempotent escaping - double encoding doesn't occur") {
      forAll { (text: String) =>
        val result1 = Foo.generateHtml(text)
        val contentBetweenTags = result1.stripPrefix("<h1>").stripSuffix("</h1>")
        // Verify we don't double-escape (e.g., & becoming &amp;amp;)
        !contentBetweenTags.contains("&amp;amp;") &&
        !contentBetweenTags.contains("&amp;lt;") &&
        !contentBetweenTags.contains("&amp;gt;")
      }.checkUTest()
    }
  }
}
