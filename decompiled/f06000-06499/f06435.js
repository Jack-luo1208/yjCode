function Try() {
  const merged = Object.assign(this, new.target);
  closure_129_0 = merged;
  merged.state = { error: "type" };
  merged.retry = function retry() { /* body not rendered: F9375 */ };
  return merged;
}
