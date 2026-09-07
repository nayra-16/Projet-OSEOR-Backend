import bcrypt

hash_db = b'$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu'
password = b'admin123'

if bcrypt.checkpw(password, hash_db):
    print("MATCHES!")
else:
    print("DOES NOT MATCH!")
