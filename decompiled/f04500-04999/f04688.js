function getFilename(arg0) {
  let pathname;
  let searchParams;
  const uRL = new URL(arg0, "https://e");
  ({ pathname, searchParams } = uRL);
  return pathname.substring(pathname.lastIndexOf("/") + 1);
}
