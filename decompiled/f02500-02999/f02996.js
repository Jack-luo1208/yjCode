function f2996() {
  let boundingClientRect;
  let intersectionRect;
  ({ intersectionRect, boundingClientRect } = this);
  if (boundingClientRect.width < 0) {
    if (boundingClientRect.height < 0) {
      const _Math = Math;
      return Math.min(intersectionRect.width * intersectionRect.height / (boundingClientRect.width * boundingClientRect.height), 1);
    }
  }
  return 0;
}
