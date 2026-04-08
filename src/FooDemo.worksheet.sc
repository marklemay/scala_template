// Scala Worksheet - Interactive demonstration of Foo.generateHtml

import foo.Foo

// Basic usage - simple text
val simple = Foo.generateHtml("Hello, World!!!sss")
// simple: String = <h1>Hello, World!</h1>

// HTML escaping - special characters
val escaped = Foo.generateHtml("<script>alert('XSS')</script>")
// escaped: String = <h1>&lt;script&gt;alert('XSS')&lt;/script&gt;</h1>

// Ampersand escaping
val ampersand = Foo.generateHtml("Rock & Roll")
// ampersand: String = <h1>Rock &amp; Roll</h1>

// Multiple special characters
val mixed = Foo.generateHtml("<div>Hello & goodbye</div>")
// mixed: String = <h1>&lt;div&gt;Hello &amp; goodbye&lt;/div&gt;</h1>

// Empty string
val empty = Foo.generateHtml("")
// empty: String = <h1></h1>

// Unicode characters
val unicode = Foo.generateHtml("Hello 世界 🌍")
// unicode: String = <h1>Hello 世界 🌍</h1>

// Quotes
val quotes = Foo.generateHtml("Say \"Hello\"")
// quotes: String = <h1>Say "Hello"</h1>

// Newlines and whitespace
val multiline = Foo.generateHtml("Line 1\nLine 2\nLine 3")
// multiline: String = <h1>Line 1\nLine 2\nLine 3</h1>

// Testing idempotency - verify no double escaping
val alreadyEscaped = Foo.generateHtml("&lt;already&gt;")
// Should escape the & in &lt; to &amp;lt;

// HTML entities
val entities = Foo.generateHtml("&nbsp;&copy;&trade;")
// entities: String = <h1>&amp;nbsp;&amp;copy;&amp;trade;</h1>

println("All demonstrations complete!")
