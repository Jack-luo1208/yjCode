function MaskedView() {
  const merged = Object.assign(this, new.target);
  merged._hasWarnedInvalidRenderMask = false;
  return merged;
}
