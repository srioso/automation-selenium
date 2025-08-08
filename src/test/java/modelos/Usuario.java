package modelos;


import net.datafaker.Faker;

public class Usuario {
    private final String name;
    private final String lastname;
    private final String zipcode;
    private final String email;

    private final String password;
    private final int day;
    private final int month;
    private final int year;

    private final String address;
    private final String country;
    private final String state;
    private final String city;
    private final String number;

    private final String subject;
    private final String message;


    public Usuario() {
        final var faker = new Faker();

        name = faker.name().firstName();
        lastname = faker.name().lastName();
        zipcode = faker.address().zipCode();

        email = faker.internet().emailAddress();
        password = faker.internet().password();
        day = faker.number().numberBetween(1,30);
        month = faker.number().numberBetween(1,12);
        year = faker.number().numberBetween(1900,2021);

        address = faker.address().fullAddress();
        country = "Australia";
        state = faker.country().capital();
        city = faker.country().capital();
        number = faker.phoneNumber().cellPhone();


        subject = faker.lorem().sentence();
        message = faker.lorem().paragraph();


    }

    public String getMessage() {
        return message;
    }

    public String getSubject() {
        return subject;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public String getLastname() {
        return lastname;
    }

    public String getZipcode() {
        return zipcode;
    }

    public String getAddress() {
        return address;
    }

    public String getCountry() {
        return country;
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public String getNumber() {
        return number;
    }

    public String getEmail() {
        return email;
    }
}
