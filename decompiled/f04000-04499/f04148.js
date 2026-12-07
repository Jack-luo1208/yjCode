function StatusBar() {
  const merged = Object.assign(this, new.target);
  merged._stackEntry = null;
  return merged;
}
