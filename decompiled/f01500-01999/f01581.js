function SyntheticError() {
  const merged = Object.assign(this, new.target);
  merged.name = "";
  return merged;
}
