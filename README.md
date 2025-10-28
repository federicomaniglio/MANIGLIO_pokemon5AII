### Database schema

```sql
create table pokemon
(
id    integer      not null
constraint pokemon_pk
primary key,
nome  varchar(255) not null,
tipo1 varchar(255) not null,
tipo2 varchar(255)
);
```

