function f10856(arg0) {
  let removeFileSystemExtensions;
  let stripInvisibleSegmentsFromPath;
  const obj = { contextKey: arg0, nameWithoutInvisible: null };
  ({ stripInvisibleSegmentsFromPath, removeFileSystemExtensions } = closure_1_0);
  const str = removeFileSystemExtensions(closure_1_0.removeFileSystemDots(closure_1_0.removeSupportedExtensions(arg0)));
  obj.nameWithoutInvisible = stripInvisibleSegmentsFromPath(str.replace(/^\//, ""));
  return obj;
}
