function AnimatedWithChildren() {
  const merged = Object.assign(this, new.target);
  merged._children = [];
  return merged;
}
