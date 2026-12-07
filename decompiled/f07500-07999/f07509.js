function formatExact(arg0) {
  if (Number.isFinite(arg0)) {
    const _Math = Math;
    const rounded = Math.round(arg0);
    return rounded.toLocaleString("en-US");
  } else {
    return "\u2014";
  }
}
