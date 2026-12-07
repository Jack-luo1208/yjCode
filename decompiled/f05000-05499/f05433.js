function encodeParam(arg0) {
  if (Array.isArray(arg0)) {
    const mapped = arg0.map(() => { /* body not rendered: F8869 */ });
    return mapped.join("/");
  } else {
    const _encodeURIComponent = encodeURIComponent;
    return encodeURIComponent(arg0.toString());
  }
}
