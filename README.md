# EvenNumberCounter

Chương trình Java đếm số phần tử chẵn trong một mảng số nguyên. Ví dụ trong
`main` sử dụng mảng `{2, 5, 8}` và in ra `So luong so chan: 2`.

## Chạy chương trình

```sh
mvn compile
java -cp target/classes EvenNumberCounter
```

## Chạy kiểm thử

```sh
mvn test
```

Các kiểm thử JUnit nằm trong `src/test/java`. Kiểm thử path coverage xét mảng
có đúng 3 phần tử, tương ứng 8 tổ hợp chẵn/lẻ của nhánh `if`.