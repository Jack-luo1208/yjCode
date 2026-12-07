function AbortSignal() {
  const merged = Object.assign(this, new.target);
  merged[closure_1_11] = false;
  return merged;
}
