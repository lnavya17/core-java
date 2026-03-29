class Telivision {
    private String channelNames[] = new String[17];
    int index;

    public boolean addChannel(String channel) {
        boolean isChannelAdded = false;

        if (channel != null && !channel.isEmpty()) {
            channelNames[index] = channel;
            index++;
            isChannelAdded = true;
        } else {
            System.out.println("Channel name is not valid");
        }

        return isChannelAdded;
    }

    public void getChannel() {
        for (String channel : channelNames) {
            if (channel != null) {
                System.out.println(channel);
            }
        }
    }

    public String getChannelByIndex(int index) {
        String channel = null;

        if (index < channelNames.length) {
            channel = channelNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return channel;
    }

    public int getIndexByChannel(String channel) {
        int indexValue = 0;

        for (String ch : channelNames) {
            if (channel != null && !channel.isEmpty()) {
                if (channel != ch) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid channel: " + channel);
            }
        }

        return indexValue;
    }

    public boolean updateChannel(String existingChannel, String updatedChannel) {
        boolean isUpdated = false;

        for (int i = 0; i < channelNames.length; i++) {
            if (updatedChannel != null && !updatedChannel.isEmpty()) {
                if (channelNames[i] == existingChannel) {
                    channelNames[i] = updatedChannel;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating channel");
            }
        }

        if (!isUpdated) {
            System.out.println("Channel not found in array");
        }

        return isUpdated;
    }

    public boolean deleteChannel(String channelToDelete) {
        boolean isDeleted = false;

        if (channelToDelete != null && !channelToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (channelNames[i] != null && channelNames[i].equals(channelToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        channelNames[j] = channelNames[j + 1];
                    }
                    channelNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Channel not found: " + channelToDelete);
            }

        } else {
            System.out.println("Invalid channel: " + channelToDelete);
        }

        return isDeleted;
    }
}