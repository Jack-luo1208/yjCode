function readableStream() {
  const fileSystemReadableStreamSource = new closure_1_7.FileSystemReadableStreamSource(super_.open(closure_1_3.FileMode.ReadOnly));
  const readableStream = new ReadableStream(fileSystemReadableStreamSource);
  return readableStream;
}
