function PrivateValueStore() {
  return Object.create(new.target.prototype);
}
