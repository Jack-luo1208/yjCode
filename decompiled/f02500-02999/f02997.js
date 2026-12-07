function f2997() {
  const intersectionRect = this.intersectionRect;
  const rootRect = this._nativeEntry.rootRect;
  const size = new closure_1_0.default(rootRect[0], rootRect[1], rootRect[2], rootRect[3]);
  if (size.width < 0) {
    if (size.height < 0) {
      const _Math = Math;
      return Math.min(intersectionRect.width * intersectionRect.height / (size.width * size.height), 1);
    }
  }
  return 0;
}
