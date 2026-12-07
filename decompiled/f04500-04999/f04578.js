function SharedObjectResource(arg0) {
  const merged = Object.assign({ retainCount: 0, disposed: false, release: null });
  merged[2] = function release() { /* body not rendered: F8531 */ };
  merged.object = arg0;
  return merged;
}
