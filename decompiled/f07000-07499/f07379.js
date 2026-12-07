function FileSystemReadableStreamSource(arg0) {
  const merged = Object.assign({ size: 1024, type: "bytes" });
  merged.handle = arg0;
  return merged;
}
