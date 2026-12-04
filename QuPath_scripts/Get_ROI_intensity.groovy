// 1. Get the number of channels in the currently open image
int nChannels = getCurrentServer().nChannels()

// 2. Generate the JSON-style string for each channel (1-indexed)
def channelString = (1..nChannels).collect { "\"channel${it}\":true" }.join(",")

//println "Detected ${nChannels} channels:"
//println channelString


selectAnnotations();
runPlugin('qupath.lib.algorithms.IntensityFeaturesPlugin', '{"pixelSizeMicrons":2.0,"region":"ROI","tileSizeMicrons":25.0,'+channelString+',"doMean":true,"doStdDev":false,"doMinMax":false,"doMedian":false,"doHaralick":false,"haralickMin":NaN,"haralickMax":NaN,"haralickDistance":1,"haralickBins":32}')
