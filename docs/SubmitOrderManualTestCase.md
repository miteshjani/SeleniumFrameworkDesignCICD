# Manual Test Case: Register, Submit an Order, and Verify Order History

## Test case details

| Field | Details |
|---|---|
| Test case ID | TC-PUR-001 |
| Title | Register a new customer, place an order, and verify it in order history |
| Objective | Confirm that a customer can register, purchase a product, receive an order confirmation, and find the order in their history |
| Priority | High |
| Preconditions | The application is available, and the tester has access to a browser. Use an email address that has not already been registered. |

## Test data

Use one row per execution. The following values mirror the current data in `src/test/java/rahulshettyacademy/data/PurchaseOrder.json`. Replace the email with an unused address if it has already been registered.

| Field | Scenario 1 | Scenario 2 |
|---|---|---|
| First name | Mitesh | Jane |
| Last name | Jani | Doe |
| Email | mitesh.registration.1@example.com | jane.registration.2@example.com |
| Mobile | 9876543210 | 9876543211 |
| Occupation | Engineer | Student |
| Gender | Male | Female |
| Password | Test@123 | Test@1234 |
| Confirm password | Same as password | Same as password |
| Product | ZARA COAT 3 | ADIDAS ORIGINAL |
| Checkout country | India | India |

## Test steps and expected results

| Step | Action | Expected result |
|---:|---|---|
| 1 | Open the application registration page at `https://rahulshettyacademy.com/client/#/auth/register`. | The Register page is displayed with fields for name, email, phone, occupation, gender, password, password confirmation, and age consent. |
| 2 | Enter the selected test data for first name, last name, email, and mobile number. | Each field accepts and displays the entered value. |
| 3 | Select the occupation and gender from the supplied test data. | The selected occupation and gender are shown as selected. |
| 4 | Enter the password in both password fields, then select the “I am 18 year or Older” checkbox. | Both password fields are populated, and the age confirmation checkbox is selected. |
| 5 | Select **Register**. | Registration succeeds and the application navigates to the login page or otherwise confirms successful registration. |
| 6 | Sign in using the registered email and password. | The product catalog is displayed. |
| 7 | Find the supplied product and select its **Add to Cart** action. | A success message appears, and the product is added to the cart. |
| 8 | Open the cart. | The cart displays the selected product. |
| 9 | Continue to checkout. | The checkout page is displayed. |
| 10 | Enter or select **India** in the country selector and choose the matching suggestion. | India is accepted as the selected country. |
| 11 | Submit the order. | The order confirmation page is displayed with the message **“Thankyou for the order.”** and an order ID. Record the order ID. |
| 12 | Open **Orders** or **My Orders** from the application navigation. | The order history page is displayed. |
| 13 | Find the product ordered in step 7. | The order history contains the selected product. |

## Pass criteria

The test passes when the user can register and sign in, the selected product appears in the cart, the order confirmation shows the expected message and an order ID, and the product appears in order history.

## Notes

- Run both scenarios independently if validating both data rows.
- Registration emails must be unique to the application. Reuse an already registered email only if the application supports that behavior.
- This test verifies that the product appears in order history; it does not validate payment processing or shipment.
