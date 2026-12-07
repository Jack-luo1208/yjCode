function ReadOnlyElement() {
  return Object.assign(this, new.target);
}
