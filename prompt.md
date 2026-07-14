Use skill /axon-ivy-html to implement EmployeeDetails.xhtml as a full-page dialog (template frame-10-full-width). Backend, CMS, and process are already done — only write the XHTML.

A single form with three panels in a two-column grid:

Personal Information: first name and last name (text inputs, both required), date of birth (date picker, required), gender (dropdown from bean, shows display name, required), national ID (optional text input)

Contact Information: email (required), phone number and address (optional text inputs), country (dropdown from bean — when changed, reset and reload the city list), city (dropdown that depends on selected country)

Employment Information: department, position, employment type (all dropdowns from bean, all required — employment type shows display name), start date (date picker, required)

At the bottom right: a Cancel link and a Proceed button that validates the full form.

All visible text comes from CMS