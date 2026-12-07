function f8869(arg0) {
  let joined;
  if (Array.isArray(arg0)) {
    const mapped = arg0.map(() => { /* body not rendered: F8869 */ });
    joined = mapped.join("/");
  } else {
    const _encodeURIComponent = encodeURIComponent;
    joined = encodeURIComponent(arg0.toString());
  }
  return joined;
}
