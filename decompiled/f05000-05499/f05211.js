function replacePart(arg0) {
  const str = arg0.replace(/^[:*]/, "");
  return str.replace(/\?$/, "");
}
