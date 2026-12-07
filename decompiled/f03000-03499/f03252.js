function normalizeRect(arg0) {
  let tmp = arg0;
  if (typeof arg0 === "number") {
    const rect = { bottom: null, left: null, right: null, top: null };
    rect.bottom = arg0;
    rect.left = arg0;
    rect.right = arg0;
    rect.top = arg0;
    tmp = rect;
  }
  return tmp;
}
