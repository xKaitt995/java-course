# Contributing to Java Programming Course

Thank you for your interest in contributing to this Java programming course! This document provides guidelines for contributing.

## How Can I Contribute?

### Reporting Issues

- Use the GitHub issue tracker to report bugs or suggest improvements
- Check if the issue already exists before creating a new one
- Provide clear descriptions and steps to reproduce (for bugs)
- Include Java version and operating system information when relevant

### Suggesting Enhancements

- Use GitHub issues to suggest new features or improvements
- Clearly describe the enhancement and its benefits
- Provide examples if applicable

### Pull Requests

1. **Fork the repository** and create your branch from `main`
2. **Make your changes** following the coding standards below
3. **Test your code** to ensure it works correctly
4. **Update documentation** if you're changing functionality
5. **Write clear commit messages** describing what and why
6. **Submit a pull request** with a clear description

## Coding Standards

### Java Code Style

- Use **4 spaces** for indentation (no tabs)
- Follow **Java naming conventions**:
  - Classes: `PascalCase` (e.g., `Calculator`, `FileManager`)
  - Methods/variables: `camelCase` (e.g., `getUserInput`, `totalScore`)
  - Constants: `UPPER_SNAKE_CASE` (e.g., `MAX_VALUE`, `DEFAULT_SIZE`)
- Add **comments** for complex logic
- Include **docstrings** for public methods and classes

Example:
```java
/**
 * Calculates the sum of two integers.
 * 
 * @param a First integer
 * @param b Second integer
 * @return Sum of a and b
 */
public static int add(int a, int b) {
    return a + b;
}
```

### Documentation

- Keep README files clear and concise
- Use proper markdown formatting
- Include code examples where appropriate
- Ensure all links work correctly

### Commit Messages

- Use present tense ("Add feature" not "Added feature")
- Use imperative mood ("Move cursor to..." not "Moves cursor to...")
- Limit first line to 72 characters
- Reference issues and pull requests when applicable

Examples:
- `Add exception handling lesson to Module 6`
- `Fix typo in OOP inheritance example`
- `Update README with new project structure`

## Module Content Guidelines

When contributing educational content:

1. **Clarity**: Explain concepts in simple, understandable terms
2. **Examples**: Provide working code examples for each concept
3. **Progression**: Ensure content builds on previous lessons
4. **Accuracy**: Verify all code compiles and runs correctly
5. **Completeness**: Include both explanation and practical application

## Testing Your Contributions

Before submitting:

- Compile all Java code to ensure no syntax errors
- Run examples to verify they work as expected
- Check that all file paths and links are correct
- Review formatting in markdown preview

## Getting Help

- Open an issue for questions about contributing
- Reference existing modules for formatting examples
- Check the [README.md](README.md) for project structure

## Code of Conduct

Please note we have a [Code of Conduct](CODE_OF_CONDUCT.md). Please follow it in all your interactions with the project.

## License

By contributing, you agree that your contributions will be licensed under the MIT License.
