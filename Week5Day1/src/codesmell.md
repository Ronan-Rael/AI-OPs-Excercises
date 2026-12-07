Prompt: Act as a senior java developer. Identify the code smells in the selected code, (a multi-use input validator for a banking app) and rank them by priority.

Priority-ranked code smells

	1. High – Uses `double` for money
	2. getValidNumber() and getValidSavingsBalance() return double.
	3. Binary floating-point can cause rounding and precision errors in banking calculations.
	4. Use BigDecimal to parse, compare, and persist monetary values.
	5. High – Infinite loops and UI mixed with validation
	6. Every method repeatedly prompts and prints directly through Scanner/System.out.
	7. Validation cannot be reused without console interaction and is difficult to unit test.
	8. Separate parsing/validation from application I/O; throw or return a validation result instead.
	9. Medium – Weak phone-number validation
	10. The regex accepts strings such as "1(2)3456789" and permits more than the expected digits/country code forms.
	11. It extracts digits with replaceAll("\\D", ""), but strips Unicode/formatting inconsistently.
	12. Use a clear digit-count/range rule or a maintained phone-number library.
	13. Medium – Repeated regex compilation and duplicate parsing logic
	14. Regex-based methods compile patterns repeatedly during retries.
	15. getValidNumber() performs both a regex check and numeric parsing.
	16. Compile reusable Pattern constants and centralize numeric parsing.
	17. Medium – Numeric validation may be incorrect
	18. The message says 12 digits total, but digitsOnly.length() <= 12 allows 000000000001.23 after the regex? The regex itself allows only 12 integer digits plus decimals, so the check is redundant.
	19. Leading zeros may remain accepted.
	20. Define an explicit precision and range using BigDecimal.scale()/precision checks.
	21. Low – Account-type validation repeats branching
	22. SAVINGS and CURRENT are compared with separate if/else statements.
	23. Switch expressions or an enum parser would scale better if account types are added.
	24. Low – Long and inconsistent validation methods
	25. Public static utility methods contain prompts, loops, parsing, and domain-specific rules.
	26. A validator should have focused methods and a dependency-injected input/output abstraction.
	27. Low – Scanner and missing input handling
	28. There is no check for sc == null, and nextLine() can fail if input handling reaches end-of-input.
	29. This is a separate concern from format validation.