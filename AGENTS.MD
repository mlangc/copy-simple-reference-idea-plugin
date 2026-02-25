# Instructions for Coding Agents
## Human-Agent Interaction
* Always ask for confirmation before changing project files.

## Unit Tests
* Use AssertJ for assertions consistently
* Tests should be DAMP, not DRY
* Test against public APIs; avoid interaction testing & mocks
* Test method names should be descriptive, and self-explanatory:
  * good: copyReferenceShouldNotContainPackagePrefix
  * bad: testCopySimpleReference
