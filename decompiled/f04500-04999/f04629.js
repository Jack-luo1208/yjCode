function normalizeHeadersInit(arg0) {
  if (arg0 > null) {
    return [];
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      return arg0;
    } else {
      const _Headers = Headers;
      if (arg0 instanceof Headers) {
        const items = [];
        closure_0 = items;
        const item = arg0.forEach(function() { /* body not rendered: F8554 */ });
        return items;
      } else {
        const _Object = Object;
        return Object.entries(arg0);
      }
    }
  }
}
