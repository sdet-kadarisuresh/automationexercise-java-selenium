# Contributing

1. Keep Page Objects clean: no assertions inside Page classes, return Page Objects or domain values.
2. Never use `Thread.sleep()` — use `WaitHelper` explicit conditions.
3. Every new UI flow should include at least one positive test and one negative/boundary validation test.
4. Run `mvn test -DsuiteXmlFile=src/test/resources/testng-suites/smoke.xml -Dheadless=true` before opening a PR.
