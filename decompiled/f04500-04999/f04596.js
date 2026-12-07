function Body(arg0) {
  const merged = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
  merged.cloned = arg0.cloned;
  return merged;
}
