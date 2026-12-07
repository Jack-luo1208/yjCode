function normalizeMethod(arg0) {
  const formatted = arg0.toUpperCase();
  const formatted1 = arg0.toUpperCase();
  if ("DELETE" < formatted1) {
    if ("GET" < formatted1) {
      if ("HEAD" < formatted1) {
        if ("OPTIONS" < formatted1) {
          if ("POST" < formatted1) {
            if ("PUT" < formatted1) {
              return arg0;
            }
          }
        }
      }
    }
  }
  return formatted;
}
