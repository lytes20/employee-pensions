## Employee Pensions:

Assume that a company has hired you to develop a Command-Line Interface (CLI) app for their Employee Pensions planning system, which they will be using to manage data about their Employees and their Pension Plans. Specifically, the system will be used in enrolling new Employees to their respective PensionPlans, and also for viewing, updating and maintaining the plan details for the employees. They want you to implement a basic Java CLI app for this purpose.

Two important needs for the company's HR managers, are the following:

1. To be able to view the list of all Employees who are qualified for Pension Plan enrollment in the current quarter of the year. They call this the Current Quarterly Enrollees report. Any Employee in the system whose period of employment has been at least 1 year, on or between the first and the last day of the current quarter and who have NOT yet been enrolled to a Pension Plan, should have their data presented in this Current Quarterly Enrollees report

2. To be able to view the list of all Employees who will be qualified for Pension Plan enrollment in the next quarter of the year. They call this the Next Quarterly Upcoming Enrollees report. Any Employee in the system whose period of employment has been at least 1 year, on or between the first and the last day of the next quarter and who have NOT yet been enrolled to a Pension Plan, should have their data presented in this Next Quarterly Upcoming Enrollees report.

Another criterion to qualify for Pension Plan enrollment is that the Employee's Yearly salary must be $100,000 or more.

An `Employee` can only be enrolled to just one `Pension Plan`. However, it is possible that some Employees may NOT have a Pension Plan, for example, if they have not yet qualified for enrollment. To be qualified, an Employee needs to have been employed for at least 1 year. Also, any given Pension Plan MUST have an Employee enrolled to it. The system MUST NOT have a Pension Plan without an Employee or for an unknown Employee.

**IMPORTANT:** Your solution model should consist of only the two entity classes, named:

- `Employee`
- `PensionPlan`

which will contain the Employee's basic data and their Pension Plan data (if applicable), respectively.

Here are the attributes for the Employee entity, including some useful descriptions and/or sample data values:
**Employee:**

```
employeeId: long,
firstName, (e.g. Daniel, Bernard, etc.)
lastName, (e.g. Agar, Shaw, etc.)
employmentDate, (e.g. 2018-01-17, 2018-10-20, etc.)
yearlySalary, (e.g. $105,945.50, $90,750.00 etc.)
```

Here are the attributes for the PensionPlan entity, including some useful descriptions and/or sample data values:
**PensionPlan:**

```
planReferenceNumber,
enrollmentDate, (e.g. 2023-01-17, 2023-09-21, etc.)
monthlyContribution, (e.g. $100.00, $950.00 etc.)
```

## Data:

Here is the company's existing data, which you are expected to create/load in the application, using an in-memory data store such as an Array or List or Hashtable:

**Employees-PensionPlan data:**

| #   | Plan Reference Number | First Name | Last Name | Yearly Salary (in USD) | Employment Date | Enrollment Date | Monthly Contribution |
| --- | --------------------- | ---------- | --------- | ---------------------- | --------------- | --------------- | -------------------- |
| 1   |                       | Daniel     | Agar      | 105,945.50             | 2025-08-17      |                 |                      |
| 2   | EX0089                | Benard     | Shaw      | 197,750.00             | 2025-02-03      | 2026-02-03      | 450.00               |
| 3   | SM2307                | Carly      | Jones     | 842,000.75             | 2024-05-16      | 2025-05-17      | $1,555.50            |
| 4   |                       | Wesley     | Schneider | 174,500.00             | 2025-04-30      |                 |                      |
| 5   |                       | Anna       | Wiltord   | 185,750.00             | 2025-09-15      |                 |                      |
| 6   |                       | Yosef      | Tesfalem  | 100,000.00             | 2025-07-31      |                 |                      |
| 7   |                       | Johnny     | Edwards   | 95,500.00              | 2025-07-09      |                 |                      |

You are required to do the following:

Using maven, create a new Java CLI Application Project for the Employee Pensions plans app, and add it to the repository.

Here are the features/functionalities that you are required to implement in code:

1. Implement a feature to print-out the list of all the Employees in JSON format. The Company requires this list to include the Pension Plan data for each Employee (if it exists) and the list is to be displayed sorted in descending order of the Employees' Yearly salaries and ascending order of their Last Names.

2. Implement a feature which prints out the data of the Current Quarterly Enrollees report, in JSON format. The Company requires this data to be displayed sorted in descending order of the Employees' employment dates.

3. Implement a feature which prints out the data of the Next Quarterly Upcoming Enrollees report, in JSON format. The Company requires this data to be displayed sorted in descending order of the Employees' employment dates and ascending order of the Yearly Salary.

4. Using Github Action, set up a CI/CD pipeline/workflow such that an automated build of your Employee-PensionPlan App project is kicked-off on the event of each code push to the repository or on each merge of a Pull Request.
