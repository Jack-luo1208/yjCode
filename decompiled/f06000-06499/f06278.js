function LoaderSuspenseStore() {
  const merged = Object.assign({ entries: null, reclaim: null });
  merged[0] = new Map();
  const map = new Map();
  merged[1] = new Set();
  const set = new Set();
  return merged;
}
