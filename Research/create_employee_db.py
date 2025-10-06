import sqlite3
import pandas as pd

def create_employee_database():
    # Read the CSV file with proper encoding handling
    try:
        df = pd.read_csv('Employee Sample Data 1.csv', encoding='utf-8')
    except UnicodeDecodeError:
        try:
            df = pd.read_csv('Employee Sample Data 1.csv', encoding='latin-1')
        except UnicodeDecodeError:
            df = pd.read_csv('Employee Sample Data 1.csv', encoding='cp1252')
    
    # Connect to SQLite database (or create it if it doesn't exist)
    conn = sqlite3.connect('employee_data.db')
    cursor = conn.cursor()

    # Create employees table with all the columns from the CSV
    cursor.execute('''
        CREATE TABLE IF NOT EXISTS employees (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            employee_id TEXT,
            full_name TEXT,
            job_title TEXT,
            department TEXT,
            business_unit TEXT,
            gender TEXT,
            ethnicity TEXT,
            age INTEGER,
            hire_date TEXT,
            annual_salary TEXT,
            bonus_percentage TEXT,
            country TEXT,
            city TEXT,
            exit_date TEXT
        )
    ''')

    # Clear existing data
    cursor.execute('DELETE FROM employees')
    
    # Insert data from CSV into the database
    for _, row in df.iterrows():
        cursor.execute('''
            INSERT INTO employees (
                employee_id, full_name, job_title, department, business_unit,
                gender, ethnicity, age, hire_date, annual_salary,
                bonus_percentage, country, city, exit_date
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        ''', (
            row.get('Employee ID', ''),
            row.get('Full Name', ''),
            row.get('Job Title', ''),
            row.get('Department', ''),
            row.get('Business Unit', ''),
            row.get('Gender', ''),
            row.get('Ethnicity', ''),
            row.get('Age', None),
            row.get('Hire Date', ''),
            row.get('Annual Salary', ''),
            row.get('Bonus %', ''),
            row.get('Country', ''),
            row.get('City', ''),
            row.get('Exit Date', '')
        ))

    # Commit changes and close the connection
    conn.commit()
    
    # Get some statistics
    cursor.execute('SELECT COUNT(*) FROM employees')
    total_count = cursor.fetchone()[0]
    
    cursor.execute('SELECT COUNT(*) FROM employees WHERE exit_date IS NOT NULL AND exit_date != ""')
    exited_count = cursor.fetchone()[0]
    
    cursor.execute('SELECT COUNT(DISTINCT department) FROM employees WHERE department IS NOT NULL AND department != ""')
    dept_count = cursor.fetchone()[0]
    
    cursor.execute('SELECT COUNT(DISTINCT country) FROM employees WHERE country IS NOT NULL AND country != ""')
    country_count = cursor.fetchone()[0]
    
    conn.close()
    
    print(f"✅ Employee database created successfully!")
    print(f"📊 Statistics:")
    print(f"   - Total employees: {total_count}")
    print(f"   - Employees who have exited: {exited_count}")
    print(f"   - Number of departments: {dept_count}")
    print(f"   - Number of countries: {country_count}")

if __name__ == "__main__":
    create_employee_database()