function Headers(arg0) {
  const self = this;
  closure_129_0 = arg0;
  this.map = {};
  if (arg0 instanceof closure_1_5) {
    const item = arg0.forEach(function() { /* body not rendered: F10244 */ }, self);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      const item1 = arg0.forEach(() => { /* body not rendered: F10245 */ }, self);
    } else if (arg0) {
      const _Object = Object;
      const ownPropertyNames = Object.getOwnPropertyNames(arg0);
      const item2 = ownPropertyNames.forEach(() => { /* body not rendered: F10246 */ }, self);
    }
  }
}
