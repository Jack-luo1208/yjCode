function spacerStyle(arg0) {
  let FALLBACK_ESTIMATED_WIDTH;
  let obj;
  try {
    obj = { width: null };
    FALLBACK_ESTIMATED_WIDTH = closure_1_1.FALLBACK_ESTIMATED_WIDTH;
  } catch (e) {
    obj.width = arg0 * FALLBACK_ESTIMATED_WIDTH;
    return obj;
  }
}
