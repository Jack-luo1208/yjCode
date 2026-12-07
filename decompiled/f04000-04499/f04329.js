function value() {
  const ownPropertyNames = Object.getOwnPropertyNames(this);
  return ownPropertyNames.values();
}
