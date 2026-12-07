function testNotFound(arg0) {
  const obj = /\+not-found$/;
  return obj.test(arg0);
}
