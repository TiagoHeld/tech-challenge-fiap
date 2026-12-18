INSERT INTO users (
    name,
    email,
    login,
    password,
    user_type,
    street,
    number,
    city,
    neighborhood,
    state,
    zip_code
) VALUES
      (
          'João Silva',
          'joao@email.com',
          'joao.silva',
          '123456',
          'RESTAURANT_OWNER',
          'Rua Augusta',
          '1500',
          'São Paulo',
          'Consolação',
          'SP',
          '01305-100'
      ),
      (
          'Maria Santos',
          'maria@email.com',
          'maria.santos',
          '123456',
          'CUSTOMER',
          'Rua Vergueiro',
          '1000',
          'São Paulo',
          'Vila Mariana',
          'SP',
          '01504-000'
      );