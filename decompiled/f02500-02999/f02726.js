function FormData() {
  const obj = Object.create(new.target.prototype);
  obj._parts = [];
  return obj;
}
