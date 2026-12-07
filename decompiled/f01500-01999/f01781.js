function processFontVariationSettings(arg0) {
  closure_0 = arg0;
  if (typeof arg0 === "string") {
    return arg0;
  } else {
    const _Object = Object;
    const keys = Object.keys(arg0);
    const sorted = keys.sort();
    const mapped = sorted.map(() => { /* body not rendered: F7750 */ });
    return mapped.join(", ");
  }
}
