function LoaderClient() {
  const merged = Object.assign({ active: null, fetchers: null });
  merged[0] = new Map();
  const map = new Map();
  merged[1] = new Map();
  const map1 = new Map();
  return merged;
}
