function EventTarget() {
  return Object.create(new.target.prototype);
}
