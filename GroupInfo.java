public class GroupInfo
{
    private int groupID;
    private int groupCount;

    public GroupInfo(int id, int count)
    {
        groupID = id;
        groupCount = count;
    }

    public int getGroupID()
    {
        return groupID;
    }

    public int getGroupCount()
    {
        return groupCount;
    }

    public void setGroupID(int id)
    {
        groupID = id;
    }

    public void setGroupCount(int count)
    {
        groupCount = count;
    }

    public String toString()
    {
        return "Group " + groupID + " (" + groupCount + ")";
    }
}