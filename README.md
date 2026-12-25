# Getting Started

## Find car:
```shell
curl -X GET "http://localhost:8080/api/crud/find-cars" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Toyota\",\"model\":\"Camry\"}"
```

## Find all cars:
```shell
curl -X GET "http://localhost:8080/api/crud/find-cars?pageNumber=1&pageSize=2" \
  -H "Content-Type: application/json"
```