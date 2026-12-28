Endpoints:
          Customer
            1 GET list: /customer
            2 GET Customer: /customer/{id}
            3 POST Customer: /customer
                            JSON: {
                                    "name": "Marcos",
                                    "lastName": "Rodriguez",
                                    "customerType": "PetOwner",
                                    "age": "40",
                                    "address": "somewhere in the wild life of a city"
                                  }
            4 POST Customer with pet: /customer
                            JSON:{
                                   "animals": [
                                                {
                                                  "type":"PET",
                                                  "name": "ORGUL",
                                                  "lastVisit": "2026-12-11",
                                                  "age": [1,2,3,1]
                                                  }
                                              ]
            5 POST Customer Bulk: /customerbulk 
            [
    {
        "name": "Anthony",
        "lastName": "Smith",
        "customerType": "PetOwner",
        "age": "39",
        "address": "somewhere in the wild life of a city"
    },
    {
        "name": "Karen",
        "lastName": "Lee",
        "customerType": "PetOwner",
        "age": "40",
        "address": "somewhere in the wild life of a city"
    },
    {
        "name": "Jeff",
        "lastName": "Wilson",
        "customerType": "PetOwner",
        "age": "42",
        "address": "somewhere in the wild life of a city"
    },
    {
        "name": "Mark",
        "lastName": "McCallo",
        "customerType": "PetOwner",
        "age": "35",
        "address": "somewhere in the wild life of a city"
    }
]
            6 Customer Add Pet: /customer/{id}
                              JSON: {"pet_id":id}
            
