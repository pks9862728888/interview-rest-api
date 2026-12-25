# Getting Started

## Find car:
```shell
curl -X GET "http://localhost:8080/api/crud/find-car" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Toyota\",\"model\":\"Camry\"}"
```

## Remove car:
```shell
curl -X DELETE "http://localhost:8080/api/crud/remove-car" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Toyota\",\"model\":\"Camry\"}"
```

## Find all cars:
```shell
curl -X GET "http://localhost:8080/api/crud/find-cars?pageNumber=1&pageSize=2" \
  -H "Content-Type: application/json"
```

## Add car:
```shell
curl -X POST "http://localhost:8080/api/crud/add-car" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Toyota\",\"model\":\"BMW\"}"
```