package bai6;

@Test
void testUpdateProfile() {
    ProfileService service = new ProfileService();
    User current = new User(1, "test@mail.com", LocalDate.of(1995, 1, 1));
    List<User> users = List.of(current, new User(2, "other@mail.com", LocalDate.of(1990, 1, 1)));

    User newProfile1 = new User(1, "new@mail.com", LocalDate.of(1996, 1, 1));
    assertNotNull(service.updateProfile(current, newProfile1, users));
    User futureBirth = new User(1, "test@mail.com", LocalDate.now().plusDays(1));
    assertNull(service.updateProfile(current, futureBirth, users));
    User duplicateEmail = new User(1, "other@mail.com", LocalDate.of(1995, 1, 1));
    assertNull(service.updateProfile(current, duplicateEmail, users));
s    User sameEmail = new User(1, "test@mail.com", LocalDate.of(1995, 1, 1));
    assertNotNull(service.updateProfile(current, sameEmail, users));
}