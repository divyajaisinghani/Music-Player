import java.util.*;

public class PlaylistDemo{
	public static void main(String[] args) {
		ArrayList<Album>albums = new ArrayList<>();

		Album album = new Album("Best of Arijit Singh","Arijit Singh");	
		album.addSong("Ae dil hai mushkil",4.29);
		album.addSong("Zaalima",5.18);
		album.addSong("Tere Bina",5.30);
		album.addSong("Raabta",3.56);
		album.addSong("Nashe Si chadh gayi",3.55);
		album.addSong("Main tera boyfriend",3.50);

		albums.add(album);

		album = new Album("Top 100 Songs of Sonu","Sonu Nigam");
		album.addSong("Kal ho na ho",5.49);
		album.addSong("Do pal",4.18);
		album.addSong("Tu Mila de",5.10);
		album.addSong("Yeh Dil",4.23);

		albums.add(album);

		LinkedList<Song> playlist = new LinkedList<>();
		albums.get(0).addToPlaylist("Zaalima",playlist);
		albums.get(0).addToPlaylist("Raabta",playlist);
		albums.get(0).addToPlaylist("Tere Bina",playlist);
		albums.get(0).addToPlaylist("Main tera boyfriend",playlist);
		albums.get(1).addToPlaylist(1,playlist);
		albums.get(1).addToPlaylist(2,playlist);
		albums.get(1).addToPlaylist(3,playlist);
		albums.get(1).addToPlaylist(4,playlist);
		albums.get(1).addToPlaylist(19,playlist);
		play(playlist);
	}
	private static void play(LinkedList<Song>playlist){
		Scanner scanner = new Scanner(System.in);
		boolean quit = false;

		boolean forward = true;

		ListIterator<Song>listIterator=playlist.listIterator();
		if(playlist.size()==0){
			System.out.println("Sorry! No Songs to play!");
			return;
		}
	System.out.println("Now Playing:" +listIterator.next());

	printMenu();
	while(!quit){
		int action = scanner.nextInt();
		scanner.nextLine();

		switch(action){
		case 0:
			quit = true;
			break;

			case 1:
			if(!forward){
				if(listIterator.hasNext()){
					listIterator.next(); //dummy next
				}
				forward=true;
			}
			if(listIterator.hasNext()){
				System.out.println("Now Playing:"+listIterator.next());
			}else{
				System.out.println("Sorry end of playlist reached!");
				forward=false;
			}
			break;

			case 2:
			if(forward){
				if(listIterator.hasPrevious()){
					listIterator.previous(); //dummy previous
				}
				forward=false;
			}
			if(listIterator.hasPrevious()){
				System.out.println("Now Playing:"+listIterator.previous());
			}else{
				System.out.println("Sorry end of playlist reached!");
				forward=true;
			}
			break;

			case 3:
			if(forward){
				if(listIterator.hasPrevious()){
					System.out.println("Now Playing:"+listIterator.previous());
					forward=false;
				}else{
					if(listIterator.hasNext()){
						System.out.println("Now Playing:"+listIterator.next());
						forward=true;
					}
				}
			}
			break;

			case 4:
			printPlaylist(playlist);
			break;

			case 5:
			printMenu();
			break;

			case 6:
			listIterator.remove();
			System.out.println("Song Removed!");
			break;
		}
	}
}
	private static void printMenu(){
		System.out.println("Actions:");
		System.out.println("0:To Quit");
		System.out.println("1:Next Song");
		System.out.println("2:previous Song");
		System.out.println("3:Replay the Current Song");
		System.out.println("4:List the songs in the playlist");
		System.out.println("5:Print the Menu");
		System.out.println("6:Delete the current song from playlist");
	}
		private static void printPlaylist(LinkedList<Song>playlist){
			Iterator<Song> iterator = playlist.iterator();
			System.out.println("List of Songs in the playlist:");
			while(iterator.hasNext()){
				System.out.println(iterator.next());
			}
			System.out.println("END OF PLAYLIST");
		}
}
