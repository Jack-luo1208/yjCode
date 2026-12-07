function safeDecodeURIComponent(arg0) {
  let decodeURIComponentResult = arg0;
  if (typeof arg0 === "string") {
    const _decodeURIComponent = decodeURIComponent;
    decodeURIComponentResult = decodeURIComponent(arg0);
  }
  return decodeURIComponentResult;
}
