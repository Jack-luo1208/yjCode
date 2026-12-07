function getFileExtension(arg0) {
  let pathname;
  let searchParams;
  const uRL = new URL(arg0, "https://e");
  ({ pathname, searchParams } = uRL);
  const str = pathname.substring(pathname.lastIndexOf("/") + 1);
  const lastIndexOfResult = str.lastIndexOf(".");
  let str2 = "";
  if (lastIndexOfResult > 0) {
    str2 = str.substring(lastIndexOfResult);
  }
  return str2;
}
