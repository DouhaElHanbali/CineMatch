# Tests to add after data-layer integration

The repository interfaces are deliberately kept independent from DAO classes.
After the entity and DAO implementations are merged, add JUnit tests for:
- registration rejects duplicate email and always creates Role.USER;
- authentication rejects invalid credentials and inactive accounts;
- evaluation rejects scores outside 0..5 and duplicate user/movie ratings;
- a user cannot modify or delete another user's evaluation;
- admin operations reject USER and visitor callers;
- recommendation generation excludes films already rated by the user.

Use small fake repository implementations in tests, or an H2 test database if that has been covered in the course.
