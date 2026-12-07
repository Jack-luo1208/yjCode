function fallbackRequireContext() {
  const error = new Error("The experimental Metro feature `require.context` is not enabled in your project.");
  throw error;
}
